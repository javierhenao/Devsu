package prueba.com.definitions;

import cucumber.api.java.en.When;
import net.thucydides.core.annotations.Steps;
import prueba.com.steps.CreacionUsuarioSteps;
import prueba.com.steps.PruebaSteps;

public class PruebaDefinition {
	
	
	@Steps
	PruebaSteps pruebaSteps;
	
	@When("^Se verifica que se ingrese al sitio$")
	public void se_verifica_que_se_ingrese_al_sitio() throws Exception {
		pruebaSteps.verificaQueIngreseAlSitioStep();
	}

}
