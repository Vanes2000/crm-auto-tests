package crm.preset.api.schedule;

import crm.preset.api.dto.RequestBodySchedule;
import crm.preset.base.BaseApiClient;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.util.Map;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;


public class CreateSchedule extends BaseApiClient {

    public void createSchedule(String token,long obdId) {

        System.out.println("Create Schedule");

        RequestBodySchedule body = requestBodySchedule(obdId);

        Map<String, Object> wrapped = Map.of("data",body);

        Response response = authSpec(token)
                .body(wrapped)
                .when()
                .post("/schedule/");

        long id = response.then()
                .statusCode(200)
                .body("code",equalTo(1))
                .body("id",notNullValue())
                .extract()
                .jsonPath()
                .getLong("id");

        System.out.println("Получен код " + response.then().extract().path("code"));

        if (id <= 0) {
            throw new IllegalStateException("id созданной смены должен быть больше 0, получено " + id);
        }

    }

    private RequestBodySchedule requestBodySchedule(long obdId) {

        if (obdId <= 0) {
            throw new IllegalArgumentException("obdId должен быть больше нуля, получено " + obdId);
        } else {
            System.out.println("Получено : " + obdId);
        }

        System.out.println("Сборка ScheduleBody");


        RequestBodySchedule body = RequestBodySchedule.builder()
                .accountId(obdId)
                .dateTarget(LocalDate.now().toString())
                .hour(11)
                .type("1")
                .period("2023-03")
                .permissionName("Оператор БД")
                .shift(1)
                .timeStart("")
                .timeEnd("")
                .datetimeEnd("")
                .build();

        return body;
    }

}
