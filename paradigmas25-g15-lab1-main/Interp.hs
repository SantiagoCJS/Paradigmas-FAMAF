-- Sacar del esqueleto final!
module Interp where
import Graphics.Gloss
import Graphics.Gloss.Data.Vector
import qualified Graphics.Gloss.Data.Point.Arithmetic as V

import Dibujo

-- Gloss provee el tipo Vector y Picture.
type ImagenFlotante = Vector -> Vector -> Vector -> Picture
type Interpretacion a = a -> ImagenFlotante

mitad :: Vector -> Vector
mitad = (0.5 V.*)

-- Interpretaciones de los constructores de Dibujo

--interpreta el operador de rotacion
interp_rotar :: ImagenFlotante -> ImagenFlotante
interp_rotar img d w h = img (d V.+ w) h ((-1) V.*w)

--interpreta el operador de espejar
interp_espejar :: ImagenFlotante -> ImagenFlotante
interp_espejar img d w h = img (d V.+ w) ((-1) V.*w) h 

--interpreta el operador de rotacion 45
interp_rotar45 :: ImagenFlotante -> ImagenFlotante
interp_rotar45 img d w h = img (d V.+  mitad (w V.+ h)) (mitad (w V.+ h)) (mitad (h V.- w))

--interpreta el operador de apilar
interp_apilar :: Float -> Float -> ImagenFlotante -> ImagenFlotante -> ImagenFlotante
interp_apilar m n f g d w h = 
    let r' = n / (m+n)
        r = m / (m+n)
        h' = r' V.* h
        imgF = f (d V.+ h') w (r V.* h)
        imgG = g d w h'
    in Pictures [imgF, imgG]

--interpreta el operador de juntar
interp_juntar :: Float -> Float -> ImagenFlotante -> ImagenFlotante -> ImagenFlotante
interp_juntar m n f g d w h =
    let r' = n / (m+n)
        r = m / (m+n)
        w' = r V.* w
        imgF = f d w' h
        imgG = g (d V.+ w') (r' V.* w) h
    in Pictures [imgF, imgG]

--interpreta el operador de encimar
interp_encimar :: ImagenFlotante -> ImagenFlotante -> ImagenFlotante
interp_encimar f g d w h = Pictures [f d w h, g d w h]


--interpreta cualquier expresion del tipo Dibujo a
--utilizar foldDib 
interp :: Interpretacion a -> Dibujo a -> ImagenFlotante
interp interp_a  = foldDib interp_a                -- Basica
                           interp_rotar            -- Rotar
                           interp_rotar45          -- Rotar45                                      
                           interp_espejar          -- Espejar          
                           interp_apilar           -- Apilar 
                           interp_juntar           -- Juntar
                           interp_encimar          -- Encimar

