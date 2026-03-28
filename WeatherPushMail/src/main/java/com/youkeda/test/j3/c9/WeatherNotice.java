package com.youkeda.test.j3.c9;

import com.alibaba.fastjson.JSON;
import com.youkeda.test.j3.c9.model.Weather;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 调用天气API -> 读取天气数据 -> 数据反序列化为对象 -> 发送邮件带上数据
 */
public class WeatherNotice {

  public static String main() {

    WeatherPicker picker = new WeatherPicker();
    String url = "https://api.seniverse.com/v3/weather/daily.json?key=SCYrvkytJze9qyzOh&location=六盘水";
    String content = picker.getPageContentSync(url);
//    System.out.println(content);

    Map contentObj = JSON.parseObject(content, Map.class);
    List results = (List) contentObj.get("results");
    Map ele = (Map)results.get(0);
    Map location = (Map) ele.get("location");
    List daily = (List) ele.get("daily");
    Map elec = (Map) daily.get(0);

    String date = (String) elec.get("date");
    String name = (String) location.get("name");
    String id = (String) location.get("id");
    String day = (String) elec.get("text_day");
    String night = (String) elec.get("text_night");
    String message = date+name+"("+id+")"+"白天"+day+"，晚间"+night+"。";

    return message;

  }
}
