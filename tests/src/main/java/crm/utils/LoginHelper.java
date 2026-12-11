package crm.utils;

import crm.adapters.pages.AuthorizationPage;
import crm.preset.generator.account.AccountPresetGenerator;
import crm.preset.model.AccountPreset;
import crm.preset.registry.PresetRegistry;
import crm.preset.role.Role;

public class LoginHelper {

    private final AccountPresetGenerator generator;
    private final PresetRegistry registry;

	public LoginHelper(AccountPresetGenerator generator, PresetRegistry registry) {
		this.generator = generator;
		this.registry = registry;
	}

        AuthorizationPage authorizationPage = new AuthorizationPage ( );

        public void loginAsManagerRetail() {
            AccountPreset preset = generator.generate(Role.MANAGER_RETAIL, registry.getRootContext());
            loginAsUserUi(preset.login(), preset.password());
        }

        //Общий метод авторизации UI
        public void loginAsUserUi ( String login , String password ) {
            authorizationPage.dataEntry ( login , password );
        }


}