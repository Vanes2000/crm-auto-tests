package crm.preset.api.schedule;

import crm.preset.api.account.dto.RequestBody;
import crm.preset.api.account.dto.RequestBodySchedule;
import crm.preset.base.BaseApiClient;
import io.restassured.response.Response;

import java.time.LocalDate;

public class CreateSchedule extends BaseApiClient {


    public void createSchedule(String token) {

        //Перед тестами надо создать учётку ОБД, после сразу поставить ОБД в смену.

        //Метод будет отправлять POST запрос на /schedule/ создавать смену на ОБД
        //запрос надо отправлять под учёткой root (берём токен)

//        Response response = authSpec(token)
//                .post()
//                .body();


//        {
//            "status_id": 1,
//                "account_id": 28,
//                "date_target": "2026-12-06",
//                "hour": 11,
//                "type": "1",
//                "period": "2023-03",
//                "permission_name": "Оператор БД",
//                "shift": 1,
//                "time_start": "",
//                "time_end": "",
//                "datetime_end": ""
//        }

        //{"code":1,"id":36}

    }

    private RequestBodySchedule requestBodySchedule() {

        RequestBodySchedule body = RequestBodySchedule.builder()
                .accountId(12)
                .dateTarget(LocalDate.now())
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

    private void getCurrentDay(){

    }

}
