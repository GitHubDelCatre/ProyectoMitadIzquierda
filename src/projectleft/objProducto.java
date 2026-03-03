package projectleft;

public class objProducto 
{
    private String nombre;
    private int vr;
    private int cant;
    private boolean disp;

    public objProducto() {
    }

    public objProducto(String nombre, int vr, boolean disp) {
        this.nombre = nombre;
        this.vr = vr;
        this.disp = disp;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVr() {
        return vr;
    }

    public void setVr(int vr) {
        this.vr = vr;
    }

    public int getCant() {
        return cant;
    }

    public void setCant(int cant) {
        this.cant = cant;
    }
    
    public boolean isDisp() {
        return disp;
    }

    public void setDisp(boolean disp) {
        this.disp = disp;
    }

    
}
