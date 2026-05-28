package parser;

import java.io.File;


/*Esta clase modela los atributos y metodos comunes a todos los distintos tipos de parser existentes en la aplicacion*/
public abstract class GeneralParser<I> {

    public abstract I parse(File subscriptionFile);

}
