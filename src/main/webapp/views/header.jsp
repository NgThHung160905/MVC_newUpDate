<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hệ thống Quản lý Khám Bệnh</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f8f9fa; }
        .sidebar { height: 100vh; position: sticky; top: 0; background-color: #343a40; color: white; padding-top: 20px; overflow-y: auto;}
        .sidebar a { color: #cfd8dc; text-decoration: none; padding: 10px 20px; display: block; border-left: 3px solid transparent; transition: all 0.3s;}
        .sidebar a:hover, .sidebar a.active { background-color: #495057; color: white; border-left: 3px solid #0d6efd;}
        .top-navbar { background-color: white; box-shadow: 0 2px 4px rgba(0,0,0,.08); padding: 15px 20px; display: flex; justify-content: space-between; align-items: center;}
        .main-content { padding: 25px; }
        .stat-card { border-radius: 10px; border: none; box-shadow: 0 4px 6px rgba(0,0,0,.05); transition: transform 0.2s;}
        .stat-card:hover { transform: translateY(-5px); }
        .stat-icon { font-size: 2.5rem; opacity: 0.8;}
        
        /* Custom Colors for Cards */
        .border-left-primary { border-left: 5px solid #4e73df !important; }
        .border-left-success { border-left: 5px solid #1cc88a !important; }
        .border-left-info { border-left: 5px solid #36b9cc !important; }
        .border-left-warning { border-left: 5px solid #f6c23e !important; }
        
        .text-primary { color: #4e73df !important; }
        .text-success { color: #1cc88a !important; }
        .text-info { color: #36b9cc !important; }
        .text-warning { color: #f6c23e !important; }
    </style>
</head>
<body>
<div class="container-fluid p-0">
    <div class="row g-0">
