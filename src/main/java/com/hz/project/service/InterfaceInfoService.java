package com.hz.project.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.hz.project.model.entity.InterfaceInfo;

/**
* @author HeZe
* @description 针对表【interface_info(接口信息表)】的数据库操作Service
* @createDate 2025-08-12 21:57:05
*/
public interface InterfaceInfoService extends IService<InterfaceInfo> {

    void validInterfaceInfo(InterfaceInfo interfaceInfo, boolean b);
}
