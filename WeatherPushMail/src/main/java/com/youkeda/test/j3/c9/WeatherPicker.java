package com.youkeda.test.j3.c9;

import com.alibaba.fastjson.JSON;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 天气数据爬取
 */
public class WeatherPicker {
    // okHttpClient 实例
    private OkHttpClient okHttpClient = new OkHttpClient();

    public WeatherPicker() {
        //1. 构建 okHttpClient 实例
        okHttpClient = new OkHttpClient();
    }

    /**
     * 根据输入的url，读取页面内容并返回
     */
    public String getPageContentSync(String url) {
        // 参数判断，未输入参数则直接返回
        if (StringUtils.isBlank(url)) {
            return null;
        }

        //2.定义一个request
        Request request = new Request.Builder().url(url).build();
        //3.使用client去请求
        Call call = okHttpClient.newCall(request);
        String result = null;
        try {
            //4.获得返回结果
            result = call.execute().body().string();
        } catch (IOException e) {
            System.out.println("request " + url + " error . ");
            e.printStackTrace();
        }

        return result;
    }

}
