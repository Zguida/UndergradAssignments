.386P
.model flat
extern _ExitProcess@4: near
extern _WriteConsoleA@20: near
extern _ReadConsoleA@20: near
extern _GetStdHandle@4: near

.data
	;For readConsole
	inputHandle		dword	?
	readBuffer		dword	1024	DUP(00h)
	charsRead	dword	?

	;For WriteConsole
	numCharToRead	dword	1024
	outputHandle	dword	?
	charWritten		dword	?

	;For AToI
	answer			dword	?
	value			dword	0
	counter			dword	0

.code
main PROC near
_main:
	_readConsole:
		;_getStdHandle(Handle)
		push	-10
		call	_GetStdHandle@4
		mov		inputHandle, eax
		
		;_readConsole(Handle, inputBuffer, #ofCharToRead, #ofCharRead)
		push	0
		push	offset charsRead
		push	numCharToRead
		push	offset readBuffer
		push	inputHandle
		call	_ReadConsoleA@20


		;AToI
		mov		eax, offset readBuffer
		mov		edx, 0
		mov		edx, 0
		mov		ecx, 0
		sub		charsRead, 2
		mov		edi, charsRead
		mov		counter, edi


		_bufferLoop:
			;grab the first byte of the buffer and place it into edx, sub '0' to give int value, increment buffer address and counter
			movzx	edx, byte ptr [eax]
			sub		edx, '0'
			inc		eax
			inc		ecx
			mov		value, edx 

			;caller Saved Register
			push	eax
			push	ecx
			push	edx

			;_multiplyTen(counter, value)
			push	value
			push	counter
			call	multiplyTen
			add		answer, eax
			sub		counter, 1

			;Reset stack
			add		esp, 8
			pop		edx
			pop		ecx
			pop		eax

			;compare counter to charsRead-2
			mov		edi, charsRead
			cmp		ecx, edi
			jne		_bufferLoop



		;_getStdHandle(Handle)
		push	-11
		call	_GetStdHandle@4
		mov		outputHandle, eax

		;_writeConsole(Handle, outputBuffer, #charsToWrite, #ofCharsWritten, 0)
		push	0
		push	offset charWritten
		push	numCharToRead
		push	offset answer
		push	outputHandle
		call	_WriteConsoleA@20


		

	push 0
	call _ExitProcess@4

main ENDP

.data
.code

multiplyTen PROC near

	_multiplyTen:
		push	ebp
		mov		ebp, esp

		mov		ecx, [ebp+8]
		mov		edx, [ebp+12]
	_start:

		cmp		ecx, 1
		je		_end

		imul	edx, 10
		dec		ecx
		cmp		ecx, 1
		jg		_start

	_end:
		mov		eax, edx
		pop		ebp
		ret

multiplyTen ENDP

END
