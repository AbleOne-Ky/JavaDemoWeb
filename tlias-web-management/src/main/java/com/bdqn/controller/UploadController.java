package com.bdqn.controller;

import com.bdqn.pojo.Result;
import com.bdqn.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RequestMapping("/upload")
@RestController
public class UploadController {

    /*@PostMapping
    public Result upload(String name, Integer  age, MultipartFile file) throws IOException {
        log.info("上传成功{}",file);

        //getOriginalFilename获取原始文件名字(就是你在前端点击上传的文件名字)getOriginalFilename
        String originalFilename = file.getOriginalFilename();

        //截取文件后缀，比如: .jpg .png这些文件的后缀，主要是查到文件的  .
        String sor = originalFilename.substring(originalFilename.lastIndexOf("."));
        //UUID.randomUUID()是Java自带的类，功能是随机生成的字符类，主要是防止文件名重复，
        String s = UUID.randomUUID().toString() + sor;

        //最后把以上的步骤弄好之后 就是把文件存到哪里了
        file.transferTo(new File("F:/develop/images/" + s));

        //如果文件大了 记得去配置文件大小，spring里面有自带的配置
        return Result.success();
    }*/

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping
    public Result upload(MultipartFile file) throws Exception {
        //getOriginalFilename文件原始名字
        log.info("文件上传名字:{}",file.getOriginalFilename());
        String upload = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        return Result.success(upload);
    }
}
