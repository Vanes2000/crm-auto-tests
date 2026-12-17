package crm.preset.api.schedule;

import crm.preset.base.BaseApiClient;

public class CreateSchedule extends BaseApiClient {



    public void createSchedule() {

        //Перед тестами надо создать учётку ОБД, после сразу поставить ОБД в смену.

        //Метод будет отправлять POST запрос на /schedule/ создавать смену на ОБД
        //запрос надо отправлять под учёткой root (берём токен)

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

}
