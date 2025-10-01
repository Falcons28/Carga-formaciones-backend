package com.dn.formaciones.component;

import org.springframework.web.multipart.MultipartFile;

public interface FileExtractor<T> {
    T extract(MultipartFile file);
}
