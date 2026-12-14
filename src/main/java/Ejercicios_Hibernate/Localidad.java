package Ejercicios_Hibernate;

import jakarta.persistence.*;

@Entity
@Table(name="localidades")
public class Localidad {
    @Id
    private String cod_loc;
    private String nombre;
    private int censo;
    private int habitantes;
    private String nom_prov;

    public Localidad() {}

    public Localidad(String cod_loc,String nombre, int censo, int habitantes, String nom_prov) {
        this.cod_loc = cod_loc;
        this.nombre = nombre;
        this.censo = censo;
        this.habitantes = habitantes;
        this.nom_prov = nom_prov;
    }
    public void setCod_loc(String cod_loc) {
        this.cod_loc = cod_loc;
    }
    public String getCod_loc() {
        return cod_loc;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCenso() {
        return censo;
    }

    public void setCenso(int censo) {
        this.censo = censo;
    }

    public int getHabitantes() {
        return habitantes;
    }

    public void setHabitantes(int habitantes) {
        this.habitantes = habitantes;
    }

    public String getNom_prov() {
        return nom_prov;
    }

    public void setNom_prov(String nom_prov) {
        this.nom_prov = nom_prov;
    }

    @Override
    public String toString() {
        return "Localidades{" +
                "cod_loc='" + cod_loc + '\'' +
                ", nombre='" + nombre + '\'' +
                ", censo=" + censo +
                ", habitantes=" + habitantes +
                ", nom_prov='" + nom_prov + '\'' +
                '}';
    }
}
