package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Enrollment 
{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	private String date;
	private String mode;
	private String status;
	
	 @OneToOne
	 @JoinColumn(name = "Uid")
	 private User user;
	 
	 @OneToOne
	 @JoinColumn(name = "Bid")
	 private Batch batches;

	 public Long getId() {
		 return id;
	 }

	 public void setId(Long id) {
		 this.id = id;
	 }

	 public String getDate() {
		 return date;
	 }

	 public void setDate(String date) {
		 this.date = date;
	 }

	 public String getMode() {
		 return mode;
	 }

	 public void setMode(String mode) {
		 this.mode = mode;
	 }

	 public String getStatus() {
		 return status;
	 }

	 public void setStatus(String status) {
		 this.status = status;
	 }

	 public User getUser() {
		 return user;
	 }

	 public void setUser(User user) {
		 this.user = user;
	 }

	 public Batch getBatches() {
		 return batches;
	 }

	 public void setBatches(Batch batches) {
		 this.batches = batches;
	 }
}
