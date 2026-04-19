public class Estudiantes {
    private Generic<Integer,Integer> dt1_es;
    private Generic<String, String> dt2_es;
    private Generic<Boolean,Boolean>dt3_es;

    public Estudiantes(int ci, String name, String carrera, int nivel,boolean reservacion) {
        dt1_es = new Generic<>(ci, nivel,null);
        dt2_es = new Generic<>(name, carrera,null);
        dt3_es=new Generic<>(null,null,reservacion);
    }

    public int getCI() {
        return dt1_es.getatributeT1();
    }

    public String getname() {
        return dt2_es.getatributeT1();
    }

    public String getcarrera() {
        return dt2_es.getatributeT2();
    }

    public int getnivel() {
        return dt1_es.getatributeT2();
    }
    public Boolean getreservacion() {
    	return dt3_es.getatribute3();
    }

public void setReservacion(boolean reservacion) {
    dt3_es.setatributeT3(reservacion);
}
  
    public String info() {
        return String.format(
            "CI:%d - %s - CARRERA:%s - NIVEL:%d - RESERVACION:%b",
            getCI(),
            getname(),
            getcarrera(),
            getnivel(),
            getreservacion()
        );
    }
}
