	package com.splitmate.entity;
	
	import jakarta.persistence.Column;
	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.Table;
	
	@Entity
	@Table(name = "users")
	public class User {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		
		private Long id;
		@Column(length = 100)
		private String name;
		@Column(length = 100, unique = true, nullable = false)
		private String email;
		@Column(length = 15)
		private String phone;
		
		public User() {

		}
		public User(String name, String email, String phone) {
			super();
			this.name = name;
			this.email = email;
			this.phone = phone;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPhone() {
			return phone;
		}
		public void setPhone(String phone) {
			this.phone = phone;
		}
		
		
	}
	
