package com.kh.semi.file;

import org.springframework.web.multipart.MultipartFile;

public interface FileService {
	
	String store(MultipartFile file);

}
