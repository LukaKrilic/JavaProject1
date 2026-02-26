CREATE DATABASE ARTICLES
GO
USE ARTICLES
GO

CREATE TABLE Article
(
	IDArticle INT PRIMARY KEY IDENTITY,
	Title NVARCHAR(300),
	Link NVARCHAR(300),
	Description NVARCHAR(900),
	PicturePath NVARCHAR(90),
	PublishedDate NVARCHAR(90),
	@Authors nvarchar(300)
)
GO

CREATE PROCEDURE createArticle
	@Title NVARCHAR(300),
	@Link NVARCHAR(300),
	@Description NVARCHAR(900),
	@PicturePath NVARCHAR(90),
	@PublishedDate NVARCHAR(90),
	@Authors nvarchar(300),
	@IDArticle INT OUTPUT
AS 
BEGIN 
	INSERT INTO Article VALUES(@Title, @Link, @Description, @PicturePath, @PublishedDate, @Authors)
	SET @IDArticle = SCOPE_IDENTITY()
END
GO

CREATE PROCEDURE updateArticle
	@Title NVARCHAR(300),
	@Link NVARCHAR(300),
	@Description NVARCHAR(900),
	@PicturePath NVARCHAR(90),
	@PublishedDate NVARCHAR(90),
	@Authors nvarchar(300),
	@IDArticle INT
AS 
BEGIN 
	UPDATE Article SET 
		Title = @Title,
		Link = @Link,
		Description = @Description,
		PicturePath = @PicturePath,
		PublishedDate = @PublishedDate,
		Authors = @Authors
	WHERE 
		IDArticle = @IDArticle
END
GO


CREATE PROCEDURE deleteArticle
	@IDArticle INT	 
AS 
BEGIN 
	DELETE  
	FROM 
			Article
	WHERE 
		IDArticle = @IDArticle
END
GO

CREATE PROCEDURE selectArticle
	@IDArticle INT
AS 
BEGIN 
	SELECT 
		* 
	FROM 
		Article
	WHERE 
		IDArticle = @IDArticle
END
GO

CREATE PROCEDURE selectArticles
AS 
BEGIN 
	SELECT * FROM Article
END
GO

CREATE PROCEDURE deleteArticles
AS 
BEGIN 
	delete FROM Article
END
GO


CREATE TABLE Authors
(
	JMBAG nvarchar(10),
	FirstName NVARCHAR(300),
	LastName NVARCHAR(300)
)
GO
CREATE PROCEDURE createAuthor
	@JMBAG nvarchar(10),
	@FirstName NVARCHAR(300),
	@LastName NVARCHAR(300)
AS 
BEGIN 
	INSERT INTO Authors VALUES(@JMBAG, @FirstName, @LastName)
END
GO

CREATE PROCEDURE selectAuthors
AS 
BEGIN 
	SELECT * FROM Authors
END
GO



create table Users
(
	UserName nvarchar(100),
	Password nvarchar(30),
	Admin int
)

create procedure createUser
	@UserName nvarchar(100),
	@Password NVARCHAR(30),
	@Admin int
AS 
BEGIN 
	INSERT INTO Users VALUES(@UserName, @Password, @Admin)
END
GO

CREATE PROCEDURE selectUsers
AS 
BEGIN 
	SELECT * FROM Users
END
GO

exec createUser 'admin', 'admin', 1

