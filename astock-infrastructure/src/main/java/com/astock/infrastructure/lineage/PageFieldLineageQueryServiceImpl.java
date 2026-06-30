package com.astock.infrastructure.lineage;

import com.astock.common.lineage.PageFieldLineageVO;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PageFieldLineageQueryServiceImpl implements PageFieldLineageQueryService {
    private final PageFieldLineageMapper mapper;

    public PageFieldLineageQueryServiceImpl(PageFieldLineageMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public List<PageFieldLineageVO> queryByPageCode(String pageCode) {
        return mapper.selectByPageCode(pageCode);
    }

    @Override
    public List<PageFieldLineageVO> queryByVoClass(String pageCode, String voClassName) {
        return mapper.selectByVoClass(pageCode, voClassName);
    }
}
