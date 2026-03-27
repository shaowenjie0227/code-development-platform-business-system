package com.example.lowcode.modules.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.lowcode.common.constant.CommonConstants;
import com.example.lowcode.modules.system.entity.SysAdmin;
import com.example.lowcode.modules.system.entity.SysAdminRole;
import com.example.lowcode.modules.system.entity.SysMenu;
import com.example.lowcode.modules.system.entity.SysRole;
import com.example.lowcode.modules.system.entity.SysRoleMenu;
import com.example.lowcode.modules.system.mapper.SysAdminMapper;
import com.example.lowcode.modules.system.mapper.SysAdminRoleMapper;
import com.example.lowcode.modules.system.mapper.SysMenuMapper;
import com.example.lowcode.modules.system.mapper.SysRoleMapper;
import com.example.lowcode.modules.system.mapper.SysRoleMenuMapper;
import com.example.lowcode.modules.system.service.SystemQueryService;
import com.example.lowcode.modules.system.vo.SysAdminVO;
import com.example.lowcode.modules.system.vo.SysMenuVO;
import com.example.lowcode.modules.system.vo.SysRoleVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class SystemQueryServiceImpl implements SystemQueryService {

    private final SysAdminMapper sysAdminMapper;
    private final SysRoleMapper sysRoleMapper;
    private final SysMenuMapper sysMenuMapper;
    private final SysAdminRoleMapper sysAdminRoleMapper;
    private final SysRoleMenuMapper sysRoleMenuMapper;

    public SystemQueryServiceImpl(SysAdminMapper sysAdminMapper,
                                  SysRoleMapper sysRoleMapper,
                                  SysMenuMapper sysMenuMapper,
                                  SysAdminRoleMapper sysAdminRoleMapper,
                                  SysRoleMenuMapper sysRoleMenuMapper) {
        this.sysAdminMapper = sysAdminMapper;
        this.sysRoleMapper = sysRoleMapper;
        this.sysMenuMapper = sysMenuMapper;
        this.sysAdminRoleMapper = sysAdminRoleMapper;
        this.sysRoleMenuMapper = sysRoleMenuMapper;
    }

    @Override
    public List<SysAdminVO> listAdmins() {
        List<SysAdmin> admins = sysAdminMapper.selectList(new LambdaQueryWrapper<SysAdmin>()
                .eq(SysAdmin::getDeleted, CommonConstants.DELETED_NO)
                .orderByDesc(SysAdmin::getId));
        return admins.stream().map(this::toAdminVO).collect(Collectors.toList());
    }

    @Override
    public List<SysRoleVO> listRoles() {
        List<SysRole> roles = sysRoleMapper.selectList(new LambdaQueryWrapper<SysRole>()
                .eq(SysRole::getDeleted, CommonConstants.DELETED_NO)
                .orderByAsc(SysRole::getId));
        return roles.stream().map(this::toRoleVO).collect(Collectors.toList());
    }

    @Override
    public List<SysMenuVO> listMenus() {
        List<SysMenu> menus = sysMenuMapper.selectList(new LambdaQueryWrapper<SysMenu>()
                .eq(SysMenu::getDeleted, CommonConstants.DELETED_NO)
                .orderByAsc(SysMenu::getSortNo)
                .orderByAsc(SysMenu::getId));
        return menus.stream().map(this::toMenuVO).collect(Collectors.toList());
    }

    @Override
    public List<SysMenuVO> listCurrentAdminMenus(Long adminId) {
        List<SysAdminRole> adminRoles = sysAdminRoleMapper.selectList(new LambdaQueryWrapper<SysAdminRole>()
                .eq(SysAdminRole::getAdminId, adminId));
        if (adminRoles.isEmpty()) {
            return new ArrayList<>();
        }
        List<Long> roleIds = adminRoles.stream().map(SysAdminRole::getRoleId).collect(Collectors.toList());
        List<SysRoleMenu> roleMenus = sysRoleMenuMapper.selectList(new LambdaQueryWrapper<SysRoleMenu>()
                .in(SysRoleMenu::getRoleId, roleIds));
        if (roleMenus.isEmpty()) {
            return new ArrayList<>();
        }
        Set<Long> menuIds = new HashSet<>();
        roleMenus.forEach(item -> menuIds.add(item.getMenuId()));
        List<SysMenu> menus = sysMenuMapper.selectList(new LambdaQueryWrapper<SysMenu>()
                .in(SysMenu::getId, menuIds)
                .eq(SysMenu::getDeleted, CommonConstants.DELETED_NO));
        return menus.stream()
                .sorted(Comparator.comparing(SysMenu::getSortNo).thenComparing(SysMenu::getId))
                .map(this::toMenuVO)
                .collect(Collectors.toList());
    }

    private SysAdminVO toAdminVO(SysAdmin entity) {
        SysAdminVO vo = new SysAdminVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }

    private SysRoleVO toRoleVO(SysRole entity) {
        SysRoleVO vo = new SysRoleVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }

    private SysMenuVO toMenuVO(SysMenu entity) {
        SysMenuVO vo = new SysMenuVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }
}
