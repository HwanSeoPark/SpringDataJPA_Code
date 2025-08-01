package com.pppspring.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@MappedSuperclass // 상속관계에서 쓰이는 어노테이션
//@Entity
public class BaseEntity {
	
	protected String createdBy;
	
	@CreationTimestamp
	protected LocalDateTime creationDate;
	
	protected String lastModifiedBy;
	
	@UpdateTimestamp // 특정 로우가 업데이트 하면 시간 자동 저장
	protected LocalDateTime lastModifiedDate;

}