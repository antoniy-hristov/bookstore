-- CREATING USER TABLE
CREATE TABLE
  `user` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `email` varchar(255) NOT NULL,
    `password` varchar(255) NOT NULL,
    `first_name` varchar(255) NOT NULL,
    `last_name` varchar(255) NOT NULL,
    `role` enum('ADMIN', 'USER') NOT NULL DEFAULT 'USER',
    PRIMARY KEY (`id`),
    UNIQUE KEY `email` (`email`)
  ) ENGINE = InnoDB AUTO_INCREMENT = 6 DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci

-- CREATING CATEGORY TABLE
CREATE TABLE
  `category` (
    `id` int unsigned NOT NULL AUTO_INCREMENT,
    `name` varchar(255) NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `name` (`name`)
  ) ENGINE = InnoDB AUTO_INCREMENT = 25 DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci

-- CREATING BOOK TABLE
CREATE TABLE
  `book` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `title` varchar(255) NOT NULL,
    `author` varchar(255) NOT NULL,
    `description` text,
    `price` decimal(10, 0) NOT NULL,
    `stock` int unsigned NOT NULL,
    `category_id` int unsigned NOT NULL,
    `cover_image_url` varchar(255) DEFAULT NULL,
    PRIMARY KEY (`id`),
    KEY `book_relation_1` (`category_id`),
    CONSTRAINT `book_relation_1` FOREIGN KEY (`category_id`) REFERENCES `category` (`id`)
  ) ENGINE = InnoDB AUTO_INCREMENT = 13 DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci

-- CREATING CART TABLE
CREATE TABLE
  `cart` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `user_id` bigint NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `user_id` (`user_id`),
    UNIQUE KEY `user_id_2` (`user_id`),
    CONSTRAINT `cart_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
  ) ENGINE = InnoDB AUTO_INCREMENT = 4 DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci

-- CREATING CART_ITEM TABLE
CREATE TABLE
  `cart_item` (
    `id` bigint NOT NULL AUTO_INCREMENT,
    `cart_id` bigint NOT NULL,
    `book_id` bigint NOT NULL,
    `quantity` int NOT NULL,
    PRIMARY KEY (`id`),
    KEY `cart_id` (`cart_id`),
    KEY `book_id` (`book_id`),
    CONSTRAINT `cart_item_ibfk_1` FOREIGN KEY (`cart_id`) REFERENCES `cart` (`id`),
    CONSTRAINT `cart_item_ibfk_2` FOREIGN KEY (`book_id`) REFERENCES `book` (`id`)
  ) ENGINE = InnoDB AUTO_INCREMENT = 8 DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci