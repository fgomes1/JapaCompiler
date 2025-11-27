package recovery;

import compiler.*;

public class First { //implementa os conjuntos first p/ alguns n.terminais

    static public final RecoverySet main = new RecoverySet();
    static public final RecoverySet declVar = new RecoverySet();
    static public final RecoverySet tipoDado = new RecoverySet();

    static {
    	main.add(new Integer(JapaCompiler.EOF));
    	declVar.add(new Integer(JapaCompiler.FECHABLOCO));
    	declVar.add(new Integer(JapaCompiler.JUTSU));
    	declVar.add(new Integer(JapaCompiler.CHAKRA));
    	tipoDado.add(new Integer(JapaCompiler.IDENT));
    	
    }
}
