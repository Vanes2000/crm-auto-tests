package crm.utils;

import crm.adapters.pages.AuthorizationPage;
import crm.preset.generator.account.AccountPresetGenerator;
import crm.preset.model.AccountPreset;
import crm.preset.registry.PresetRegistry;
import crm.preset.role.Role;

public class LoginHelper {

    private final AccountPresetGenerator generator;
    private final PresetRegistry registry;

	public LoginHelper(AccountPresetGenerator generator,PresetRegistry registry) {
		this.generator = generator;
		this.registry = registry;
	}


        AuthorizationPage authorizationPage = new AuthorizationPage ( );

        public void loginAsManagerRetail() {
            AccountPreset preset = generator.generate(Role.MANAGER_RETAIL, registry.getRootContext());
            loginAsUserUi(preset.login(), preset.password());
        }

//        public void loginAsManagerRetail1 ( ) {
//
////            loginAsUserUi ( "M_v1_1.1" , UserConfig.getPassword ( "M_v1_1.1" ) );
//        }
//
//        public void loginAsDBA ( ) {
//
////            loginAsUserUi ( "domnin" , UserConfig.getPassword ( "domnin" ) );
//        }
//
//        public void loginAsManagerLogistic ( ) {
////            loginAsUserUi ( "Logistics_m_auth" , UserConfig.getPassword ( "Logistics_m_auth" ) );
//        }

        //Общий метод авторизации UI
        public void loginAsUserUi ( String login , String password ) {
            authorizationPage.dataEntry ( login , password );
        }


}