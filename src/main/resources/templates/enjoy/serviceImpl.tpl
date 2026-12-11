package #(packageConfig.serviceImplPackage);

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import #(packageConfig.mapperPackage).#(table.buildMapperClassName());
import #(packageConfig.servicePackage).#(table.buildServiceClassName());
import #(packageConfig.entityPackage).#(table.buildEntityClassName());
import #(packageConfig.basePackage).dto.#(table.buildEntityClassName())SaveDTO;
import #(packageConfig.basePackage).dto.#(table.buildEntityClassName())UpdateDTO;
import #(packageConfig.basePackage).dto.#(table.buildEntityClassName())QueryDTO;
import #(packageConfig.basePackage).vo.#(table.buildEntityClassName())VO;
import #(packageConfig.basePackage).converter.#(table.buildEntityClassName())Converter;
import org.springframework.stereotype.Service;

@Service
public class #(table.buildServiceImplClassName()) extends ServiceImpl<#(table.buildMapperClassName()), #(table.buildEntityClassName())>
            implements #(table.buildServiceClassName()) {

    private final #(table.buildEntityClassName())Converter converter = #(table.buildEntityClassName())Converter.INSTANCE;

    @Override
    public Long save(#(table.buildEntityClassName())SaveDTO dto) {
        #(table.buildEntityClassName()) e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(#(table.buildEntityClassName())UpdateDTO dto) {
        #(table.buildEntityClassName()) e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public #(table.buildEntityClassName())VO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<#(table.buildEntityClassName())VO> page(#(table.buildEntityClassName())QueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<#(table.buildEntityClassName())> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<#(table.buildEntityClassName())> entPage = page(page, qw);
        Page<#(table.buildEntityClassName())VO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}