package com.yu.takeout.service;

import com.mybatisflex.core.service.IService;
import com.mybatisflex.core.paginate.Page;
import com.yu.takeout.entity.Agents;
import com.yu.takeout.dto.AgentsSaveDTO;
import com.yu.takeout.dto.AgentsUpdateDTO;
import com.yu.takeout.dto.AgentsQueryDTO;
import com.yu.takeout.vo.AgentsVO;

public interface AgentsService extends IService<Agents> {

    Long save(AgentsSaveDTO dto);
    Boolean update(AgentsUpdateDTO dto);
    AgentsVO detail(Long id);
    Page<AgentsVO> page(AgentsQueryDTO qo);
}