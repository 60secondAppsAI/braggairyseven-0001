package com.braggairyseven.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairyseven.domain.Document;
import com.braggairyseven.dto.DocumentDTO;
import com.braggairyseven.dto.DocumentSearchDTO;
import com.braggairyseven.dto.DocumentPageDTO;
import com.braggairyseven.dto.DocumentConvertCriteriaDTO;
import com.braggairyseven.service.GenericService;
import com.braggairyseven.dto.common.RequestDTO;
import com.braggairyseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DocumentService extends GenericService<Document, Integer> {

	List<Document> findAll();

	ResultDTO addDocument(DocumentDTO documentDTO, RequestDTO requestDTO);

	ResultDTO updateDocument(DocumentDTO documentDTO, RequestDTO requestDTO);

    Page<Document> getAllDocuments(Pageable pageable);

    Page<Document> getAllDocuments(Specification<Document> spec, Pageable pageable);

	ResponseEntity<DocumentPageDTO> getDocuments(DocumentSearchDTO documentSearchDTO);
	
	List<DocumentDTO> convertDocumentsToDocumentDTOs(List<Document> documents, DocumentConvertCriteriaDTO convertCriteria);

	DocumentDTO getDocumentDTOById(Integer documentId);







}





