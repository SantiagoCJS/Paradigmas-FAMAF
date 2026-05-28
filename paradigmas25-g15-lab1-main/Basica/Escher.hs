module Basica.Escher where
import Graphics.Gloss
import Dibujo
import Interp
import Basica.Comun

data Figura = Triangulo | Vacia
type Escher = Figura
type Basica = Escher


-- el dibujo u
dibujoU :: Dibujo Escher -> Dibujo Escher
dibujoU p = encimar4 (Espejar $ Rotar45 p)

-- el dibujo t
dibujoT :: Dibujo Escher -> Dibujo Escher
dibujoT d =
    let r1 = Espejar $ Rotar45 d
        r2 = r270 r1
    in Encimar d (Encimar r1 r2)

-- lado con nivel de detalle
lado :: Int -> Dibujo Escher -> Dibujo Escher
lado 0 _ = Basica Vacia  -- no deberia pasar
lado 1 p = cuarteto (Basica Vacia) (Basica Vacia) (Rotar (dibujoT p)) (dibujoT p)
lado n d =
        let l = lado (n-1) d
        in cuarteto l l (Rotar (dibujoT d)) (dibujoT d)

-- esquina con nivel de detalle en base a la figura p
esquina :: Int -> Dibujo Escher -> Dibujo Escher
esquina 0 _ = Basica Vacia  -- no deberia pasar
esquina 1 p = cuarteto (Basica Vacia) (Basica Vacia) (Basica Vacia) (dibujoU p)
esquina n d = 
        let l = lado (n-1) d
        in cuarteto (esquina (n-1) d) l (Rotar l) (dibujoU d)

-- por suerte no tenemos que poner el tipo!
noneto p q r s t u v w x = Apilar 1 2 
                           (Juntar 1 2 p (Juntar 1 1 q r))
                           (Apilar 1 1 (Juntar 1 2 s (Juntar 1 1 t u)) (Juntar 1 2 v (Juntar 1 1 w x)))
   
-- el dibujo de Escher:
escher :: Int -> Escher -> Dibujo Escher
escher n e =
    let p = esquina n $ pureDib e
        q = lado n $ pureDib e
        r = r270 p
        s = Rotar q
        t = dibujoU $ pureDib e
        u = r270 q
        v = Rotar p
        w = r180 q
        x = r180 p
    in noneto p q r s t u v w x

interpBas :: Escher -> ImagenFlotante
interpBas Triangulo = trianguloBorde
interpBas Vacia = nada
