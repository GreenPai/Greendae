package kr.co.greendae.service;

import kr.co.greendae.dto.term.TermDTO;
import kr.co.greendae.dto.user.TermsDTO;
import kr.co.greendae.entity.user.Terms;
import kr.co.greendae.repository.user.TermsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TermsService {

    private final TermsRepository termsRepository;
    private final ModelMapper modelMapper;

    public TermsDTO findTerms() {

        Optional<Terms> optTerms = termsRepository.findById(1);

        if (optTerms.isPresent()) {
            TermsDTO termsDTO = modelMapper.map(optTerms.get(), TermsDTO.class);
            return termsDTO;
        }

        return null;
    }

    /**
     *  관리자 페이지 
     *  이용약관 수정
     */
    public void updateTerms(TermDTO termDTO){

        Optional<Terms> optTerms = termsRepository.findById(1);

        if (optTerms.isPresent()) {
            Terms terms = optTerms.get();
            terms.setPrivacy(termDTO.getPrivacy());
            terms.setTerms(termDTO.getTerms());

            log.info("서비스 페이지 약관 수정 :" +String.valueOf(terms));
        }

    }
}
