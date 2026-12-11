package com.yu.takeout.converter;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import java.util.List;

import com.yu.takeout.entity.Agents;
import com.yu.takeout.dto.AgentsSaveDTO;
import com.yu.takeout.dto.AgentsUpdateDTO;
import com.yu.takeout.vo.AgentsVO;

@Mapper(componentModel = "spring")
public interface AgentsConverter {

    AgentsConverter INSTANCE = Mappers.getMapper(AgentsConverter.class);

    Agents toEntity(AgentsSaveDTO dto);

    void updateEntity(AgentsUpdateDTO dto, @MappingTarget Agents entity);

    AgentsVO toVo(Agents entity);

    List<AgentsVO> toVoList(List<Agents> list);
}