import 'package:flutter/material.dart';

void main() {
  runApp(const MatrixLabApp());
}

class MatrixLabApp extends StatelessWidget {
  const MatrixLabApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Matrix-Lab',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(
          seedColor: const Color(0xFF658A6D),
          brightness: Brightness.light,
        ),
        useMaterial3: true,
      ),
      home: const MatrixLabHomePage(),
    );
  }
}

class MatrixLabHomePage extends StatelessWidget {
  const MatrixLabHomePage({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Matrix-Lab')),
      body: const Center(
        child: Padding(
          padding: EdgeInsets.all(24),
          child: Column(
            mainAxisSize: MainAxisSize.min,
            children: [
              Icon(Icons.hub_outlined, size: 56),
              SizedBox(height: 16),
              Text(
                'Matrix-Lab',
                style: TextStyle(fontSize: 24, fontWeight: FontWeight.w600),
              ),
              SizedBox(height: 8),
              Text(
                'Laboratório de estudos do protocolo Matrix.',
                textAlign: TextAlign.center,
              ),
              SizedBox(height: 16),
              Chip(label: Text('Fundação Flutter')),
            ],
          ),
        ),
      ),
    );
  }
}
