/**
 * 
 */
package org.lapaloma.festival.vo;
/**
*
* actor: Clase que realiza ....
* @author Rodrigo Moreno Voytseshuk - IES Virgen de la Paloma
* @date 4 may 2026
*
*
*/
import java.util.List;

public class actor extends participante{
	private int nivelIngles;
    private List<actor> apadrinados;

    public int getNivelIngles() { return nivelIngles; }
    public void setNivelIngles(int nivelIngles) { this.nivelIngles = nivelIngles; }

    public List<actor> getApadrinados() { return apadrinados; }
    public void setApadrinados(List<actor> apadrinados) { this.apadrinados = apadrinados; }
}


