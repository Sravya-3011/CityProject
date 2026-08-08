package com.klef.soa.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;

@Entity
public class City
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long cityId;
	@Column(nullable=false,length=100)
	private String name;
	@Column(nullable=false,length=100)
	private String type;
	@Column(nullable=false,length=100)
	private String status;
	@Column(nullable=false,length=100)
	private String location;
	
	@CreationTimestamp
	private LocalDateTime createdAt;
	@UpdateTimestamp
	private LocalDateTime updatedAt;
	public Long getCityId() {
		return cityId;
	}
	public void setCityId(Long cityId) {
		cityId = cityId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
	@Override
	public String toString() {
		return "City [CityId=" + cityId + ", name=" + name + ", type=" + type + ", status=" + status + ", location="
				+ location + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + "]";
	}
	
}
