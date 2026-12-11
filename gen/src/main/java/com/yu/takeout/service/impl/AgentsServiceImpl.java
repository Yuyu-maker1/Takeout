package com.yu.takeout.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.yu.takeout.mapper.AgentsMapper;
import com.yu.takeout.service.AgentsService;
import com.yu.takeout.entity.Agents;
import com.yu.takeout.dto.AgentsSaveDTO;
import com.yu.takeout.dto.AgentsUpdateDTO;
import com.yu.takeout.dto.AgentsQueryDTO;
import com.yu.takeout.vo.AgentsVO;
import com.yu.takeout.converter.AgentsConverter;
import org.springframework.stereotype.Service;

@Service
public class AgentsServiceImpl extends ServiceImpl<AgentsMapper, Agents>
            implements AgentsService {

    private final AgentsConverter converter = AgentsConverter.INSTANCE;

    @Override
    public Long save(AgentsSaveDTO dto) {
        Agents e = converter.toEntity(dto);
        // createUser/updateUser 可在填充器或此处设值
        save(e);
        return e.getId();
    }

    @Override
    public Boolean update(AgentsUpdateDTO dto) {
        Agents e = getById(dto.getId());
        if (e == null) return false;
        converter.updateEntity(dto, e);
        return updateById(e);
    }

    @Override
    public AgentsVO detail(Long id) {
        return converter.toVo(getById(id));
    }

    @Override
    public Page<AgentsVO> page(AgentsQueryDTO qo) {
        int pn = qo.getPageNumber() == null ? 1 : qo.getPageNumber();
        int ps = qo.getPageSize() == null ? 10 : qo.getPageSize();
        Page<Agents> page = new Page<>(pn, ps);

        QueryWrapper qw = QueryWrapper.create();
        // 关键字/业务条件在此补充，例如：
        // if (qo.getKeyword() != null && !qo.getKeyword().isBlank()) { ... }
        if (qo.getOrderBy() != null && !qo.getOrderBy().isBlank()) {
            qw.orderBy(qo.getOrderBy());
        } else {
            qw.orderBy("create_time desc");
        }

        Page<Agents> entPage = page(page, qw);
        Page<AgentsVO> voPage = new Page<>(entPage.getPageNumber(), entPage.getPageSize());
        voPage.setRecords(converter.toVoList(entPage.getRecords()));
        voPage.setTotalRow(entPage.getTotalRow());
        return voPage;
    }
}