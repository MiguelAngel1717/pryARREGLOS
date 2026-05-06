public class DispositivoSeguro {
    private String nombre;
    private String direccionIp;
    private int nivelRiesgo;
    private boolean activo;

    public DispositivoSeguro(String nombre,String direccionIp,int niverRiesgo,boolean activo){
        this.nombre=nombre;
        this.direccionIp=direccionIp;
        this.nivelRiesgo=niverRiesgo;
        this.activo=activo;
    }


    public  String setNombre(String nombre) {
        if(nombre==null){
            return "no se permiten nulos en el nombre";
        }
        if(nombre.length()<2){
            return "el nombre no puede tener menos de dos caracateres";
        }
        this.nombre=nombre;
        return "Nombre actualizado";
    }
    public String getNombre(){
        return nombre;
    }

    public String setNivelRiesgo(int nivel){
        if(nivel>=1 && nivel<10){
            nivelRiesgo=nivel;
            return "Nivel de riesgo actualizado";
        }else{
            return "Nivel fuera de rango (1-10)";
        }
    }

    public void setActivo(boolean activo){
        this.activo=activo;
    }
    public boolean getActivo(){
        return activo;
    }

    public DispositivoSeguro() {
    }
}
