module Basica.BasicaDoble where
import Dibujo
import Interp
import Basica.Comun

data Figura = Triangulo | TrainguloVioleta

ejemplo :: Dibujo Figura
ejemplo = Apilar 1 1 (Basica Triangulo) (Rotar (Basica TrainguloVioleta))

interpBas :: Figura -> ImagenFlotante
interpBas Triangulo = triangulo
interpBas TrainguloVioleta = trianguloVioleta
