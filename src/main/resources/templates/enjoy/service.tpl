package #(packageConfig.servicePackage);

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import #(packageConfig.entityPackage).#(table.buildEntityClassName());
import #(packageConfig.basePackage).dto.#(table.buildEntityClassName())SaveDTO;
import #(packageConfig.basePackage).dto.#(table.buildEntityClassName())UpdateDTO;
import #(packageConfig.basePackage).dto.#(table.buildEntityClassName())QueryDTO;
import #(packageConfig.basePackage).vo.#(table.buildEntityClassName())VO;

public interface #(table.buildServiceClassName()) extends IService<#(table.buildEntityClassName())> {

    Long save(#(table.buildEntityClassName())SaveDTO dto);
    Boolean update(#(table.buildEntityClassName())UpdateDTO dto);
    #(table.buildEntityClassName())VO detail(Long id);
    Page<#(table.buildEntityClassName())VO> page(#(table.buildEntityClassName())QueryDTO qo);
}