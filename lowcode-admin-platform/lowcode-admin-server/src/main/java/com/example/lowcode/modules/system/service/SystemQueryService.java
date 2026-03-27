package com.example.lowcode.modules.system.service;

import com.example.lowcode.modules.system.vo.SysAdminVO;
import com.example.lowcode.modules.system.vo.SysMenuVO;
import com.example.lowcode.modules.system.vo.SysRoleVO;

import java.util.List;

public interface SystemQueryService {

    List<SysAdminVO> listAdmins();

    List<SysRoleVO> listRoles();

    List<SysMenuVO> listMenus();

    List<SysMenuVO> listCurrentAdminMenus(Long adminId);
}
