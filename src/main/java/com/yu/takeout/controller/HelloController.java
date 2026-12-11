package com.yu.takeout.controller;

import com.yu.takeout.common.ResultVo;
import com.yu.takeout.entity.Student;
import com.yu.takeout.service.FileService;
import com.yu.takeout.service.HelloService;
import com.yu.takeout.service.HiService;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.yu.takeout.entity.Consumer;

import javax.xml.transform.Result;

@RestController
@Validated
@RequiredArgsConstructor //使用loombook自动添加构造方法
public class HelloController {

    @Value("${address}")
    private String address;

    @Value("${age}")
    private int age;

    @Value("${consumer.username}")
    private String username;

    @Autowired
    private Consumer consumer;
//    @Value("${consumer.hobby}")
//    List <String>hobby;

//    @GetMapping("/hi")
//    public String hi(){
//        return "address = " + address + " , age = " + age;
//    }

//@Autowired
//private HiService hiService;//字段注入，不推荐

    private final HiService hiService;

//    public HelloController(HiService hiService) {
//        this.hiService = hiService;
//    }//构造器注入

    @GetMapping("/sayHi")
    public String sayHi() {
        return hiService.sayHi();
    }
    // 新增：读取当前环境的提示语，如果配置文件没读到，默认给"未知环境"
    @Value("${env.desc:未知环境}")
    private String envDesc;

    //  新增演示接口：查看多环境配置
    @GetMapping("/env")
    public String showEnv() {
        return "当前系统环境信息：" + envDesc +
                "（地址=" + address + "，消费者=" + consumer.getUsername() + "）";
    }

    @Value("${info:欢迎}")
    String info;

//    @Autowired
//    HelloService helloService;

    @GetMapping("/hi" )
    public Consumer hello(@NotBlank(message="name不能为空") String name){
        return  consumer;
    }
    @GetMapping("/info/{id}")
    ResultVo<String> info(@PathVariable String id){
        return ResultVo.success(info+"id:"+id);
//        return info+"id:"+id;
        }

    @PostMapping("/add")
    ResultVo<Student> add(@RequestBody  Student student){
        return ResultVo.success(student);
    }

}

