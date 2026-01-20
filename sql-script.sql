DROP DATABASE IF EXISTS `kitchen_app`;
CREATE DATABASE `kitchen_app`;
USE `kitchen_app`;

CREATE TABLE `users` (
    `username` VARCHAR(50) NOT NULL,
    `password` VARCHAR(100) NOT NULL,
    `enabled` BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (`username`),
    UNIQUE KEY (`username`)
);

CREATE TABLE `users_identities` (
	`id` INT AUTO_INCREMENT,
	`username` VARCHAR(50) NOT NULL,
    `provider` VARCHAR(50), -- Google/Github/DefaultApp
    `provider_user_id` VARCHAR(100),
    `email` VARCHAR(50),
	`created_at` DATETIME NOT NULL,
    PRIMARY KEY (`id`)
    -- FOREIGN KEY (`username`) REFERENCES `users`(`username`)
);

CREATE TABLE `authorities` (
	`username` VARCHAR(50) NOT NULL,
    `authority` VARCHAR(50) NOT NULL,
    FOREIGN KEY (`username`) REFERENCES `users`(`username`)
);

CREATE TABLE `products`(
	`id` INT AUTO_INCREMENT,
    `dish` VARCHAR(50) NOT NULL,
    `description` VARCHAR(255),
    `image_url` VARCHAR(255),
    `price` DECIMAL(10, 2) NOT NULL,
	PRIMARY KEY (`id`)
);

INSERT INTO `products` (`dish`, `description`, `price`) VALUES
	('Grilled Salmon', 'Served with lemon butter sauce and grilled vegetables.', 18.99),
	('Caesar Salad', 'Crisp romaine with parmesan, croutons, and Caesar dressing.', 9.99),
	('Margherita Pizza', 'Classic pizza with tomato, mozzarella, and fresh basil.', 13.49),
	('Tomato Basil Soup', 'Creamy tomato soup with a hint of garlic and fresh basil.', 6.99);
    
INSERT INTO `users` VALUES
	('mary', '{noop}mary123', true);
    
INSERT INTO `authorities` VALUES
	('mary', 'ROLE_ADMIN'),
	('mary', 'ROLE_USER');
    
INSERT INTO `users_identities` (`username`, `provider`, `email`, `created_at`) VALUES
	('mary', 'DEFAULT', 'mary@gmail.com', '2016-01-01');

