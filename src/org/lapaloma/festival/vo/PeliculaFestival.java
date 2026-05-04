/**
 * 
 */
package org.lapaloma.festival.vo;
/**
*
* PeliculaFestival: Clase que realiza ....
* @author Rodrigo Moreno Voytseshuk - IES Virgen de la Paloma
* @date 4 may 2026
*
*
*/
import java.util.Date;

public class PeliculaFestival {
    private pelicula pelicula;
    private festival festival;
    private Date anyoParticipacion;

    public pelicula getPelicula() { return pelicula; }
    public void setPelicula(pelicula pelicula) { this.pelicula = pelicula; }

    public festival getFestival() { return festival; }
    public void setFestival(festival festival) { this.festival = festival; }

    public Date getAnyoParticipacion() { return anyoParticipacion; }
    public void setAnyoParticipacion(Date anyoParticipacion) { this.anyoParticipacion = anyoParticipacion; }
}