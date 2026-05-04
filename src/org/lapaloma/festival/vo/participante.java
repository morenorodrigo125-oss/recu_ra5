/**
 * 
 */
package org.lapaloma.festival.vo;
/**
*
* participante: Clase que realiza ....
* @author Rodrigo Moreno Voytseshuk - IES Virgen de la Paloma
* @date 4 may 2026
*
*
*/
import java.util.List;
public class participante {
	protected int identificador;
    protected String sexo;
    protected String nombre;
    protected String nacionalidad;

    public int getIdentificador() { return identificador; }
    public void setIdentificador(int identificador) { this.identificador = identificador; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }
}
	
	


