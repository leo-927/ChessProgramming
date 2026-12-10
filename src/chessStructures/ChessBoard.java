package chessStructures;

// Class to define the bitboards some state primitives and methods
public class ChessBoard {
	
	public static final int WHITE = 0;

	public static final int BLACK = 1;

	public static final int ALL = 2;
	
	public static final char[] PIECE_TO_CHAR = {'P', 'N', 'B', 'R', 'Q', 'K', 'p', 'n', 'b', 'r', 'q', 'k'};
	
	public static final char[] PIECE_TO_ICON = {'♙', '♘', '♗', '♖', '♕', '♔','♟', '♞', '♝', '♜', '♛', '♚'};
	// Index for each piece
	public static final int EMPTY = -1;
	public static final int WHITE_PAWN = 0;
	public static final int WHITE_KNIGHT = 1;
	public static final int WHITE_BISHOP = 2;
	public static final int WHITE_ROOK = 3;
	public static final int WHITE_QUEEN = 4;
	public static final int WHITE_KING = 5;
	public static final int BLACK_PAWN = 6;
	public static final int BLACK_KNIGHT = 7;
	public static final int BLACK_BISHOP = 8;
	public static final int BLACK_ROOK = 9;
	public static final int BLACK_QUEEN = 10;
	public static final int BLACK_KING = 11;

	 // These are 12 bitboards one for each piece/color combo
	// the value is where the piece is located in the board
	// for example only one rook on a1 would be 0...01 inside the 
	// white rooks bitboard
	long [] pieceBB= new long[12];
	
	// 3 bitboards to save the occupancy of the board
	long [] occupancyBB = new long [3];
	
	// Each square save the piece it holds
	int [] mailbox = new int [64];
	
	int sideToMove;
	
	int castelingRights;
	
	int enPassantSquare;
	
	int halfMoveClock;
	
	int fullMoveNumber;
	
	ChessBoard() {
		clearBoard();
	}
	
	void setBit(int piece,int sq) {
		pieceBB[piece] |= (1L << sq);
		mailbox[sq] = piece;
	}
	
	void clearBit(int piece, int sq) {
		pieceBB[piece] &= ~(1L << sq);
		mailbox[sq] = -1;
	}
	
	boolean isBitSet(long bitboard, int sq) {
		return (bitboard & (1L<<sq)) !=0 ;
	}
	
	void clearBoard() {
		java.util.Arrays.fill(pieceBB, 0);
		java.util.Arrays.fill(occupancyBB, 0);
		java.util.Arrays.fill(mailbox, EMPTY);
		enPassantSquare = -1;
		halfMoveClock = 0;
		fullMoveNumber = 1;
		sideToMove = WHITE;
	}
	
	void printBoard() {
		for (int rank=7; rank>=0;rank--) {
			System.out.print(rank);
			for (int file=0; file<=7;file++) {
				int piece = mailbox[rank*8+file];
				if (piece !=-1) {
				System.out.print(PIECE_TO_CHAR[piece]+" "); 
			}
				else {
					System.out.print(". ");
				}
				}
			System.out.print("\n");
		}
		System.out.print("1 2 3 4 5 6 7 8");
	}
	
	void printBoardIcons() {
		for (int rank=7; rank>=0;rank--) {
			System.out.print(rank);
			for (int file=0; file<=7;file++) {
				int piece = mailbox[rank*8+file];
				if (piece !=-1) {
				System.out.print(PIECE_TO_ICON[piece]+" "); 
			}
				else {
					System.out.print(". ");
				}
				}
			System.out.print("\n");
		}
		System.out.print("1 2 3 4 5 6 7 8");
	}
}
