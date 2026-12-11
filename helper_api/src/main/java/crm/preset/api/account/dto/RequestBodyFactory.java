package crm.preset.api.account.dto;

import crm.preset.model.AccountContext;
import crm.preset.role.Role;
import net.bytebuddy.asm.Advice;
import net.datafaker.Faker;

import java.util.Locale;
import java.util.UUID;

public class RequestBodyFactory {

	private final Faker faker = new Faker(new Locale("ru"));
	private final Faker enFaker = new Faker(new Locale("en"));

	public RequestBody create(Role role,AccountContext context) {

		if (role == null) {
			throw new IllegalArgumentException("role не должен быть null");
		}
		if (context == null) {
			throw new IllegalArgumentException("context не должен быть null");
		}

		String suffix = "_" + UUID.randomUUID().toString().substring(0,6);

		RequestBody body = RequestBody.builder()
				.fio(faker.name().nameWithMiddle())
				.name(faker.name().lastName())
				.username(enFaker.credentials().username() + suffix)
				.password(faker.credentials().password(8,16,true,true,true))
				.email("test_" + suffix.substring(1) + "@mail.ru")
				.telefon(faker.numerify("89#########"))
				.birthday(faker.timeAndDate().birthday(18,65).toString())
				.directionJson(role.getDirectionJson())
				.objectType(role.getObjectType())
				.permissionId(role.getPermissionId())
				.officeId(role.getOfficeId())
				.color(role.getColor())
				.isChief(role.isChief())
				.chiefId((int) context.id())
				.build();

		return body;
	}

}
