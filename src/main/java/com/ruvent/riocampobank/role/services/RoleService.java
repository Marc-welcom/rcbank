package com.ruvent.riocampobank.role.services;

import com.ruvent.riocampobank.res.Response;
import com.ruvent.riocampobank.role.entity.Role;

import java.util.List;

public interface RoleService {

    Response<Role> createRole(Role roleRequest);

    Response<Role> updateRole(Role roleRequest);

    Response<List<Role>> getAllRoles();

    Response<?> deleteRole(Long id);

}
