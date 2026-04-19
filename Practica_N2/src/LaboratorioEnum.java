
public enum LaboratorioEnum {

    LAB1(new Laboratorios(1, "Lab Redes", true, 9, 30, "Lunes")),
    LAB2(new Laboratorios(2, "Lab Redes", true, 10, 30, "Lunes")),
    LAB3(new Laboratorios(3, "Lab Redes", true, 11, 30, "Lunes")),
    LAB4(new Laboratorios(4, "Lab Redes", true, 12, 30, "Lunes")),
    LAB5(new Laboratorios(5, "Lab Redes", true, 13, 30, "Lunes")),
    LAB6(new Laboratorios(6, "Lab Redes", true, 14, 30, "Lunes")),

    LAB7(new Laboratorios(7, "Lab Programacion", true, 9, 25, "Martes")),
    LAB8(new Laboratorios(8, "Lab Programacion", true, 10, 25, "Martes")),
    LAB9(new Laboratorios(9, "Lab Programacion", true, 11, 25, "Martes")),
    LAB10(new Laboratorios(10, "Lab Programacion", true, 12, 25, "Martes")),
    LAB11(new Laboratorios(11, "Lab Programacion", true, 13, 25, "Martes")),
    LAB12(new Laboratorios(12, "Lab Programacion", true, 14, 25, "Martes")),

    LAB13(new Laboratorios(13, "Lab Electronica", true, 9, 20, "Miercoles")),
    LAB14(new Laboratorios(14, "Lab Electronica", true, 10, 20, "Miercoles")),
    LAB15(new Laboratorios(15, "Lab Electronica", true, 11, 20, "Miercoles")),
    LAB16(new Laboratorios(16, "Lab Electronica", true, 12, 20, "Miercoles")),
    LAB17(new Laboratorios(17, "Lab Electronica", true, 13, 20, "Miercoles")),
    LAB18(new Laboratorios(18, "Lab Electronica", true, 14, 20, "Miercoles")),

    LAB19(new Laboratorios(19, "Lab Base de Datos", true, 9, 35, "Jueves")),
    LAB20(new Laboratorios(20, "Lab Base de Datos", true, 10, 35, "Jueves")),
    LAB21(new Laboratorios(21, "Lab Base de Datos", true, 11, 35, "Jueves")),
    LAB22(new Laboratorios(22, "Lab Base de Datos", true, 12, 35, "Jueves")),
    LAB23(new Laboratorios(23, "Lab Base de Datos", true, 13, 35, "Jueves")),
    LAB24(new Laboratorios(24, "Lab Base de Datos", true, 14, 35, "Jueves")),

    LAB25(new Laboratorios(25, "Lab Multimedia", true, 9, 40, "Viernes")),
    LAB26(new Laboratorios(26, "Lab Multimedia", true, 10, 40, "Viernes")),
    LAB27(new Laboratorios(27, "Lab Multimedia", true, 11, 40, "Viernes")),
    LAB28(new Laboratorios(28, "Lab Multimedia", true, 12, 40, "Viernes")),
    LAB29(new Laboratorios(29, "Lab Multimedia", true, 13, 40, "Viernes")),
    LAB30(new Laboratorios(30, "Lab Multimedia", true, 14, 40, "Viernes"));

    private Laboratorios laboratorio;

    LaboratorioEnum(Laboratorios laboratorio) {
        this.laboratorio = laboratorio;
    }

    public Laboratorios getLaboratorio() {
        return laboratorio;
    }

}
