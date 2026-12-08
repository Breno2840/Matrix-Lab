import 'package:flutter_test/flutter_test.dart';
import 'package:matrix_lab/main.dart';

void main() {
  testWidgets('shows the Matrix-Lab home screen', (tester) async {
    await tester.pumpWidget(const MatrixLabApp());

    expect(find.text('Matrix-Lab'), findsNWidgets(2));
    expect(
      find.text('Laboratório de estudos do protocolo Matrix.'),
      findsOneWidget,
    );
    expect(find.text('Fundação Flutter'), findsOneWidget);
  });
}
