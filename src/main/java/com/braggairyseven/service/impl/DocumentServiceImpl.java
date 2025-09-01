package com.braggairyseven.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggairyseven.dao.GenericDAO;
import com.braggairyseven.service.GenericService;
import com.braggairyseven.service.impl.GenericServiceImpl;
import com.braggairyseven.dao.DocumentDAO;
import com.braggairyseven.domain.Document;
import com.braggairyseven.dto.DocumentDTO;
import com.braggairyseven.dto.DocumentSearchDTO;
import com.braggairyseven.dto.DocumentPageDTO;
import com.braggairyseven.dto.DocumentConvertCriteriaDTO;
import com.braggairyseven.dto.common.RequestDTO;
import com.braggairyseven.dto.common.ResultDTO;
import com.braggairyseven.service.DocumentService;
import com.braggairyseven.util.ControllerUtils;





@Service
public class DocumentServiceImpl extends GenericServiceImpl<Document, Integer> implements DocumentService {

    private final static Logger logger = LoggerFactory.getLogger(DocumentServiceImpl.class);

	@Autowired
	DocumentDAO documentDao;

	


	@Override
	public GenericDAO<Document, Integer> getDAO() {
		return (GenericDAO<Document, Integer>) documentDao;
	}
	
	public List<Document> findAll () {
		List<Document> documents = documentDao.findAll();
		
		return documents;	
		
	}

	public ResultDTO addDocument(DocumentDTO documentDTO, RequestDTO requestDTO) {

		Document document = new Document();

		document.setDocumentId(documentDTO.getDocumentId());


		document.setTitle(documentDTO.getTitle());


		document.setFile(documentDTO.getFile());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		document = documentDao.save(document);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Document> getAllDocuments(Pageable pageable) {
		return documentDao.findAll(pageable);
	}

	public Page<Document> getAllDocuments(Specification<Document> spec, Pageable pageable) {
		return documentDao.findAll(spec, pageable);
	}

	public ResponseEntity<DocumentPageDTO> getDocuments(DocumentSearchDTO documentSearchDTO) {
	
			Integer documentId = documentSearchDTO.getDocumentId(); 
 			String title = documentSearchDTO.getTitle(); 
 			String file = documentSearchDTO.getFile(); 
 			String sortBy = documentSearchDTO.getSortBy();
			String sortOrder = documentSearchDTO.getSortOrder();
			String searchQuery = documentSearchDTO.getSearchQuery();
			Integer page = documentSearchDTO.getPage();
			Integer size = documentSearchDTO.getSize();

	        Specification<Document> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, documentId, "documentId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, title, "title"); 
			
			spec = ControllerUtils.andIfNecessary(spec, file, "file"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("title")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("file")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Document> documents = this.getAllDocuments(spec, pageable);
		
		//System.out.println(String.valueOf(documents.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(documents.getTotalPages()));
		
		List<Document> documentsList = documents.getContent();
		
		DocumentConvertCriteriaDTO convertCriteria = new DocumentConvertCriteriaDTO();
		List<DocumentDTO> documentDTOs = this.convertDocumentsToDocumentDTOs(documentsList,convertCriteria);
		
		DocumentPageDTO documentPageDTO = new DocumentPageDTO();
		documentPageDTO.setDocuments(documentDTOs);
		documentPageDTO.setTotalElements(documents.getTotalElements());
		return ResponseEntity.ok(documentPageDTO);
	}

	public List<DocumentDTO> convertDocumentsToDocumentDTOs(List<Document> documents, DocumentConvertCriteriaDTO convertCriteria) {
		
		List<DocumentDTO> documentDTOs = new ArrayList<DocumentDTO>();
		
		for (Document document : documents) {
			documentDTOs.add(convertDocumentToDocumentDTO(document,convertCriteria));
		}
		
		return documentDTOs;

	}
	
	public DocumentDTO convertDocumentToDocumentDTO(Document document, DocumentConvertCriteriaDTO convertCriteria) {
		
		DocumentDTO documentDTO = new DocumentDTO();
		
		documentDTO.setDocumentId(document.getDocumentId());

	
		documentDTO.setTitle(document.getTitle());

	
		documentDTO.setFile(document.getFile());

	

		
		return documentDTO;
	}

	public ResultDTO updateDocument(DocumentDTO documentDTO, RequestDTO requestDTO) {
		
		Document document = documentDao.getById(documentDTO.getDocumentId());

		document.setDocumentId(ControllerUtils.setValue(document.getDocumentId(), documentDTO.getDocumentId()));

		document.setTitle(ControllerUtils.setValue(document.getTitle(), documentDTO.getTitle()));

		document.setFile(ControllerUtils.setValue(document.getFile(), documentDTO.getFile()));



        document = documentDao.save(document);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public DocumentDTO getDocumentDTOById(Integer documentId) {
	
		Document document = documentDao.getById(documentId);
			
		
		DocumentConvertCriteriaDTO convertCriteria = new DocumentConvertCriteriaDTO();
		return(this.convertDocumentToDocumentDTO(document,convertCriteria));
	}







}
