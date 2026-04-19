public class Laboratorios {
	private Generic<Integer,Integer> dt1_lab;
	private Generic<String,String> dt2_lab;
	private Generic<Boolean,Boolean> dt3_lab;
	private int ocupados;
	private int[] espera;
	private int contEspera;
	public Laboratorios(int id, String lab, boolean disponible, int horarios, int puestos,String dias) {
		dt1_lab = new Generic<>(id, horarios, puestos);
		dt2_lab = new Generic<>(lab, dias, null);
		dt3_lab = new Generic<>(null, null, disponible);
		 ocupados = 0;
		 espera = new int[20];
		    contEspera = 0;
	}
	
	public String getdias() {
		return dt2_lab.getatributeT2();
	}
	
	public int getId() {
		return dt1_lab.getatributeT1();
	}
	
	public String getlab() {
		return dt2_lab.getatributeT1();
	}
	
	public Boolean getdisponible() {
		return dt3_lab.getatribute3();
	}
	
	public int gethorarios() {
		return dt1_lab.getatributeT2();
	}
	public void setdisponible(boolean disponible) {
	    dt3_lab.setatributeT3(disponible);
	}
	public int getpuestos() {
		return dt1_lab.getatribute3();
	}
	
	public int getOcupados() {
	    return ocupados;
	}

	public void setOcupados(int ocupados) {
	    this.ocupados = ocupados;
	}

	public boolean hayEspacio() {
	    return ocupados < getpuestos();
	}
	public void agregarEspera(int ci) {
	    espera[contEspera] = ci;
	    contEspera++;
	}

	public int getContEspera() {
	    return contEspera;
	}
	public int obtenerPrimeroEspera() {
	    int ci = espera[0];

	    for (int i = 0; i < contEspera - 1; i++) {
	        espera[i] = espera[i + 1];
	    }

	    contEspera--;

	    return ci;
	}
	public String info() {
        return String.format(
            "ID:%d - Laboratorio:%s - Disponible:%b - Puestos:%d - Horario:%d - Día:%s",
            getId(),
            getlab(),
            getdisponible(),
            getpuestos(),
            gethorarios(),
            getdias()
            
        );
    }
}