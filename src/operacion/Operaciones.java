package operacion;

public class Operaciones {
    public int sumar(String a, Long b ){
        long numero = Long.parseLong(a);
        return (int) (numero+b.longValue());

    }
    public long sumar(Long a , Long b){



        return a.longValue()+b.longValue();
    }
}
