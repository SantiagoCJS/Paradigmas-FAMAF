module Dibujo where

-- Definir el lenguaje via constructores de tipo
data Dibujo a = Basica a 
    | Rotar (Dibujo a) 
    | Rotar45 (Dibujo a)  
    | Espejar (Dibujo a) 
    | Apilar Float Float (Dibujo a) (Dibujo a)   
    | Juntar Float Float (Dibujo a) (Dibujo a)  
    | Encimar (Dibujo a) (Dibujo a)              
      deriving (Eq, Show)

-- Composición n-veces de una función con sí misma.
comp :: (a -> a) -> Int -> a -> a
comp _ 0 a = a
comp f n a = comp f (n-1) (f a) 


-- Rotaciones de múltiplos de 90.
r180 :: Dibujo a -> Dibujo a
r180 = comp Rotar 2

r270 :: Dibujo a -> Dibujo a
r270 = comp Rotar 3

-- Pone una figura sobre la otra, ambas ocupan el mismo espacio.
apilarFig :: Dibujo a -> Dibujo a -> Dibujo a
apilarFig = Apilar 1 1


-- Pone una figura al lado de la otra, ambas ocupan el mismo espacio.
juntarFig :: Dibujo a -> Dibujo a -> Dibujo a
juntarFig = Juntar 1 1

-- Superpone una figura con otra.
superponerFig :: Dibujo a -> Dibujo a -> Dibujo a
superponerFig = Encimar


-- Dadas cuatro dibujos las ubica en los cuatro cuadrantes.
-- Pensamos en el cuadrante MATEMÁTICO
cuarteto :: Dibujo a -> Dibujo a -> Dibujo a -> Dibujo a -> Dibujo a
cuarteto fig1 fig2 fig3 fig4 = apilarFig (juntarFig fig1 fig2) (juntarFig fig3 fig4)

-- Una dibujo repetido con las cuatro rotaciones, superpuestas.
encimar4 :: Dibujo a -> Dibujo a
encimar4 fig = superponerFig (superponerFig fig (Rotar fig)) (superponerFig (r180 fig) (r270 fig))


-- Cuadrado con la misma figura rotada i * 90, para i ∈ {0, ..., 3}.
-- No confundir con encimar4!
ciclar :: Dibujo a -> Dibujo a
ciclar fig = cuarteto fig (Rotar fig) (r180 fig) (r270 fig)

-- Transfomar un valor de tipo a como una Basica.
pureDib :: a -> Dibujo a
pureDib = Basica


-- map para nuestro lenguaje.
mapDib :: (a -> b) -> Dibujo a -> Dibujo b
mapDib f (Basica x) = Basica (f x)
mapDib f (Rotar x) = Rotar (mapDib f x)
mapDib f (Rotar45 x) = Rotar45 (mapDib f x)
mapDib f (Espejar x) = Espejar (mapDib f x)
mapDib f (Apilar n m x y) = Apilar n m (mapDib f x) (mapDib f y)
mapDib f (Juntar n m x y) = Juntar n m (mapDib f x) (mapDib f y)
mapDib f (Encimar x y) = Encimar (mapDib f x) (mapDib f y)


-- mapDib' es una versión de mapDib que toma otro tipo de funcións
mapDib' :: (a -> Dibujo b) -> Dibujo a -> Dibujo b
mapDib' f (Basica x) = f x
mapDib' f (Rotar x) = Rotar (mapDib' f x)
mapDib' f (Rotar45 x) = Rotar45 (mapDib' f x)
mapDib' f (Espejar x) = Espejar (mapDib' f x)
mapDib' f (Apilar n m x y) = Apilar n m (mapDib' f x) (mapDib' f y)
mapDib' f (Juntar n m x y) = Juntar n m (mapDib' f x) (mapDib' f y)
mapDib' f (Encimar x y) = Encimar (mapDib' f x) (mapDib' f y)


-- Funcion de fold para Dibujos a
foldDib :: (a -> b) -> (b -> b) -> (b -> b) -> (b -> b) ->
       (Float -> Float -> b -> b -> b) -> 
       (Float -> Float -> b -> b -> b) -> 
       (b -> b -> b) ->
       Dibujo a -> b

foldDib fBas fRot fRot45 fEsp fApi fJun fEnc = f
     where
         f (Basica x) = fBas x
         f (Rotar x) = fRot (f x)
         f (Rotar45 x) = fRot45 (f x)
         f (Espejar x) = fEsp (f x)
         f (Apilar n m x y) = fApi n m (f x) (f y)
         f (Juntar n m x y) = fJun n m (f x) (f y)
         f (Encimar x y) = fEnc (f x) (f y)
