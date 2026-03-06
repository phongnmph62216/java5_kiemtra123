-- SELECT TOP (1000) [ngay_sinh]
--       ,[id]
--       ,[ma_tac_gia]
--       ,[mo_ta]
--       ,[quoc_tich]
--       ,[ten_tac_gia]
--   FROM [kiemtra_java5_sd20304].[dbo].[tacgia]


insert into tacgia (ma_tac_gia, ten_tac_gia, ngay_sinh, quoc_tich, mo_ta)
values ('TG001', 'Nguyen Van A', '1980-01-01', 'Vietnam', 'Tac gia noi tieng');
insert into tacgia (ma_tac_gia, ten_tac_gia, ngay_sinh, quoc_tich, mo_ta)
values ('TG002', 'Le Thi B', '1990-05-15', 'Vietnam', 'Tac gia tre');
insert into tacgia (ma_tac_gia, ten_tac_gia, ngay_sinh, quoc_tich, mo_ta)
values ('TG003', 'Tran Van C', '1975-10-20', 'Vietnam', 'Tac gia co kinh nghiem');




-- SELECT TOP (1000) [gia]
--       ,[id]
--       ,[tacgia_id]
--       ,[masach]
--       ,[tensach]
--       ,[theloai]
--   FROM [kiemtra_java5_sd20304].[dbo].[sach]


insert into sach (masach, tensach, theloai, gia, tacgia_id)
values ('MS001', 'Sach A', 'Van Hoc', 100000, 1);
insert into sach (masach, tensach, theloai, gia, tacgia_id)
values ('MS002', 'Sach B', 'Khoa Hoc', 150000, 2);
insert into sach (masach, tensach, theloai, gia, tacgia_id)
values ('MS003', 'Sach C', 'Lich Su', 120000, 3);
