package ming.domain.mapper;



import feign.Param;
import ming.domain.dataobject.PermissionDO;
import ming.domain.dataobject.PermissionDOExample;

import java.util.List;

public interface PermissionDOMapper {
    long countByExample(PermissionDOExample example);

    int deleteByExample(PermissionDOExample example);

    int deleteByPrimaryKey(Long id);

    int insert(PermissionDO row);

    int insertSelective(PermissionDO row);

    List<PermissionDO> selectByExample(PermissionDOExample example);

    PermissionDO selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("row") PermissionDO row, @Param("example") PermissionDOExample example);

    int updateByExample(@Param("row") PermissionDO row, @Param("example") PermissionDOExample example);

    int updateByPrimaryKeySelective(PermissionDO row);

    int updateByPrimaryKey(PermissionDO row);
    /**
     * 查询 APP 端所有被启用的权限
     *
     * @return
     */
    List<PermissionDO> selectAppEnabledList();
}