/**
 * 
 */
package org.lapaloma.festival.vo;
/**
*
* pelicula: Clase que realiza ....
* @author Rodrigo Moreno Voytseshuk - IES Virgen de la Paloma
* @date 4 may 2026
*
*
*/
import java.util.Date;

public class pelicula {
    private int identificador;
    private String nombre;
    private Date anyoFinalizacion;
    private Date fechaEstreno;
    private Director director; 

    public int getIdentificador() { return identificador; }
    public void setIdentificador(int identificador) { this.identificador = identificador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Date getAnyoFinalizacion() { return anyoFinalizacion; }
    public void setAnyoFinalizacion(Date anyoFinalizacion) { this.anyoFinalizacion = anyoFinalizacion; }

    public Date getFechaEstreno() { return fechaEstreno; }
    public void setFechaEstreno(Date fechaEstreno) { this.fechaEstreno = fechaEstreno; }

    public Director getDirector() { return director; }
    public void setDirector(Director director) { this.director = director; }
}