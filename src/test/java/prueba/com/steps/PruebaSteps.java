package prueba.com.steps;

import net.thucydides.core.annotations.Step;
import prueba.com.pageobjects.CreacionUsuarioPage;
import prueba.com.pageobjects.PruebaPage;

public class PruebaSteps {
	
	PruebaPage pruebaPage;
	
	@Step
	public void verificaQueIngreseAlSitioStep() {
		pruebaPage.Pruebamain(null);
		}

}
