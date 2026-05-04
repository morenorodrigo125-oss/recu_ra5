/**
 * 
 */
package org.lapaloma.festival.vo;
/**
*
* ActorPelicula: Clase que realiza ....
* @author Rodrigo Moreno Voytseshuk - IES Virgen de la Paloma
* @date 4 may 2026
*
*
*/

public class ActorPelicula {
    private actor actor;
    private pelicula pelicula;
    private boolean esActorPrincipal;

    public actor getActor() { return actor; }
    public void setActor(actor actor) { this.actor = actor; }

    public pelicula getPelicula() { return pelicula; }
    public void setPelicula(pelicula pelicula) { this.pelicula = pelicula; }

    public boolean isEsActorPrincipal() { return esActorPrincipal; }
    public void setEsActorPrincipal(boolean esActorPrincipal) { this.esActorPrincipal = esActorPrincipal; }
}