module Pred where

import Dibujo

type Pred a = a -> Bool

--Para la definiciones de la funciones de este modulo, no pueden utilizar
--pattern-matching, sino alto orden a traves de la funcion foldDib, mapDib 

-- Dado un predicado sobre básicas, cambiar todas las que satisfacen
-- el predicado por el resultado de llamar a la función indicada por el
-- segundo argumento con dicha figura.
-- Por ejemplo, `cambiar (== Triangulo) (\x -> Rotar (Basica x))` rota
-- todos los triángulos.
cambiar :: Pred a -> (a -> Dibujo a) -> Dibujo a -> Dibujo a
cambiar p f  = mapDib' (\x -> if p x then f x else pureDib x)

-- Alguna básica satisface el predicado.
anyDib :: Pred a -> Dibujo a -> Bool
anyDib p = foldDib p id id id (\n m x y -> x || y) (\n m x y -> x || y) (||) 

-- Todas las básicas satisfacen el predicado.
allDib :: Pred a -> Dibujo a -> Bool
allDib p = foldDib p id id id (\n m x y -> x && y) (\n m x y -> x && y) (&&)

-- Hay 4 rotaciones seguidas.
esRot360 :: Eq a => Pred (Dibujo a) -- Dibujo a -> Bool
esRot360 fig | fig == comp Rotar 4 fig = True
             | otherwise = False
             
-- Hay 2 espejados seguidos.
esFlip2 :: Eq a => Pred (Dibujo a) -- Dibujo a -> Bool
esFlip2 fig | fig == comp Espejar 2 fig = True
            | otherwise = False


data Superfluo = RotacionSuperflua | FlipSuperfluo deriving (Eq, Show)

---- Chequea si el dibujo tiene una rotacion superflua
errorRotacion :: Dibujo a -> [Superfluo]
errorRotacion dib = foldDib fBas fRot fRot45 fEsp fApi fJun fEnc dib 0
  where
    fBas _ n | n < 360   = []
             | otherwise = [RotacionSuperflua]

    fRot rec n = rec (n + 90)  -- Sumamos 90° al contador de rotaciones
    fRot45 rec n = rec (n + 45)  -- Sumamos 45°
    fEsp rec n = rec n  -- Espejado no cambia la cantidad de rotaciones
    fApi _ _ rec1 rec2 n = rec1 n ++ rec2 n  -- Procesamos ambas figuras
    fJun _ _ rec1 rec2 n = rec1 n ++ rec2 n
    fEnc rec1 rec2 n = rec1 n ++ rec2 n


-- Chequea si el dibujo tiene un flip superfluo
errorFlip :: Dibujo a -> [Superfluo]
errorFlip dib = foldDib fBas fRot fRot45 fEsp fApi fJun fEnc dib 0
  where
    fBas _ n | n < 2   = []
             | otherwise = [FlipSuperfluo]

    fRot rec n = rec n      -- Sumamos 90° al contador de rotaciones
    fRot45 rec n = rec n    -- Sumamos 45°
    fEsp rec n = rec (n+1)  -- Espejado no cambia la cantidad de rotaciones
    fApi _ _ rec1 rec2 n = rec1 n ++ rec2 n  -- Procesamos ambas figuras
    fJun _ _ rec1 rec2 n = rec1 n ++ rec2 n
    fEnc rec1 rec2 n = rec1 n ++ rec2 n


-- Aplica todos los chequeos y acumula todos los errores, y
-- sólo devuelve la figura si no hubo ningún error.
checkSuperfluo :: Dibujo a -> Either [Superfluo] (Dibujo a)
checkSuperfluo dib = 
    let
        rotaciones = errorRotacion dib       -- Detecta rotaciones innecesarias
        flips = errorFlip dib                -- Detecta espejados innecesarios
    in
        if null rotaciones && null flips
            then Right dib                   -- No hay errores, devolvemos la figura original
            else Left (rotaciones ++ flips)  -- Hay errores, devolvemos la lista de advertencias
